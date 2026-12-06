export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Alert {
  id: string;
  reference: string;
  branchCode: string;
  approvedBy?: string;
  updatedAt: string;
  productCode: string;
  riskBand?: string;
  attempts: number;
  channel: string;
  status?: string;
  amount: number;
  priority: number;
  reasonCode?: string;
  expiryDate: string;
  accountId: string;
  feeAmount?: number;
  createdAt: string;
  term: number;
  ratePercent?: number;
  effectiveDate: string;
  externalId: string;
  active?: boolean;
  limitAmount: number;
  dueDate: string;
  customerId?: string;
  score: number;
  region: string;
  currency?: string;
  note: string;
}
