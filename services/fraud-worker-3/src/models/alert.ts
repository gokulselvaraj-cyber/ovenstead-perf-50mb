export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Alert {
  id: string;
  updatedAt: string;
  effectiveDate: string;
  term?: number;
  status: string;
  limitAmount: number;
  channel?: string;
  region: string;
  reference: string;
  priority?: number;
  accountId: string;
  amount: number;
  currency?: string;
  active: boolean;
  approvedBy: string;
  branchCode?: string;
  externalId: string;
  createdAt: string;
  expiryDate?: string;
  attempts: number;
  ratePercent: number;
  customerId?: string;
  score: number;
  reasonCode: string;
  feeAmount?: number;
  productCode: string;
  riskBand: string;
  note?: string;
  dueDate: string;
}
