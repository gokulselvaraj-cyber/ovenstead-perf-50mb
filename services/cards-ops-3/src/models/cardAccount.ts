export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface CardAccount {
  id: string;
  priority: number;
  active: boolean;
  riskBand?: string;
  customerId: string;
  status: string;
  score?: number;
  region: string;
  reference: string;
  currency?: string;
  createdAt: string;
  limitAmount: number;
  feeAmount?: number;
  accountId: string;
  reasonCode: string;
  term?: number;
  expiryDate: string;
  externalId: string;
  attempts?: number;
  updatedAt: string;
  note: string;
  ratePercent?: number;
  branchCode: string;
  productCode: string;
  dueDate?: string;
  amount: number;
  channel: string;
  approvedBy?: string;
  effectiveDate: string;
}
