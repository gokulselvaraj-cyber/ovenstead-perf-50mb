export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Employer {
  id: string;
  attempts: number;
  priority: number;
  productCode?: string;
  channel: string;
  branchCode: string;
  riskBand?: string;
  region: string;
  updatedAt: string;
  status?: string;
  reasonCode: string;
  expiryDate: string;
  accountId?: string;
  feeAmount: number;
  customerId: string;
  score?: number;
  term: number;
  ratePercent: number;
  active?: boolean;
  effectiveDate: string;
  externalId: string;
  reference?: string;
  amount: number;
  createdAt: string;
  currency?: string;
  dueDate: string;
  note: string;
  approvedBy?: string;
  limitAmount: number;
}
