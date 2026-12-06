export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Beneficiary {
  id: string;
  amount: number;
  status: string;
  productCode?: string;
  dueDate: string;
  effectiveDate: string;
  feeAmount?: number;
  reasonCode: string;
  externalId: string;
  score?: number;
  updatedAt: string;
  accountId: string;
  currency?: string;
  riskBand: string;
  region: string;
  approvedBy?: string;
  note: string;
  reference: string;
  createdAt?: string;
  active: boolean;
  attempts: number;
  ratePercent?: number;
  priority: number;
  branchCode: string;
  customerId?: string;
  channel: string;
  expiryDate: string;
  term?: number;
  limitAmount: number;
}
