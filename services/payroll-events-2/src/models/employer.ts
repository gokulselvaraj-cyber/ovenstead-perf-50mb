export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Employer {
  id: string;
  dueDate: string;
  ratePercent: number;
  term?: number;
  accountId: string;
  reference: string;
  createdAt?: string;
  channel: string;
  region: string;
  limitAmount?: number;
  active: boolean;
  note: string;
  updatedAt?: string;
  approvedBy: string;
  reasonCode: string;
  attempts?: number;
  currency: string;
  riskBand: string;
  productCode?: string;
  effectiveDate: string;
  status: string;
  customerId?: string;
  amount: number;
  branchCode: string;
  expiryDate?: string;
  feeAmount: number;
  priority: number;
  externalId?: string;
  score: number;
}
